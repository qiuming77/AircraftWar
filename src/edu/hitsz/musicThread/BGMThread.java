package edu.hitsz.musicThread;

import javax.sound.sampled.*;
import java.io.*;


public class BGMThread extends Thread {
    private String filename;
    private AudioFormat audioFormat;
    private byte[] samples;
    private boolean stopped;
    public void setStopped(boolean stopped) {this.stopped = stopped;}

    public BGMThread(String filename){
        this.filename = filename;
        reverseMusic();
    }

    public void reverseMusic(){
        try{
            AudioInputStream stream = AudioSystem.getAudioInputStream(new File(filename));
            audioFormat = stream.getFormat();
            samples = getSamples(stream);
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] getSamples(AudioInputStream stream){
        int size = (int) (stream.getFrameLength()*audioFormat.getFrameSize());
        byte [] samples = new byte[size];
        DataInputStream dataInputStream = new DataInputStream(stream);
        try{
            dataInputStream.readFully(samples);
        }catch (IOException e){
            e.printStackTrace();
        }
        return samples;
    }

    public void play (InputStream source){
        int size = (int) (audioFormat.getFrameSize()*audioFormat.getSampleRate());
        byte [] buffer = new byte[size];
        SourceDataLine dataLine = null;
        DataLine.Info info = new DataLine.Info(SourceDataLine.class, audioFormat);
        try {
            dataLine = (SourceDataLine) AudioSystem.getLine(info);
            dataLine.open(audioFormat,size);
        } catch (LineUnavailableException e){
            e.printStackTrace();
        }

        dataLine.start();
        try{
            int numBytesRead = 0;
            while (numBytesRead != -1&& !stopped &&! this.isInterrupted()){
                numBytesRead = source.read(buffer,0,buffer.length);
                if(numBytesRead != -1){
                    dataLine.write(buffer,0,numBytesRead);
                }
            }
        } catch (IOException ex){
            ex.printStackTrace();
        }

        dataLine.drain();
        dataLine.close();

    }

    @Override
    public void run(){
        int bytesRead = 0;
        InputStream stream = new ByteArrayInputStream(samples);
        while (true){
            try{
                bytesRead = stream.read(samples,0,samples.length);
            } catch(IOException e){
                throw new RuntimeException(e);
            }
            if(bytesRead == -1){
                try{
                    bytesRead=stream.read(samples,0,samples.length);
                    stream=AudioSystem.getAudioInputStream(new File(filename));
                    play(stream);
                } catch (UnsupportedAudioFileException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }


}
