package game;

import java.util.ArrayList;

public class MoveRecorder {

    private ArrayList<Memento> record = new ArrayList<>();

    public void saveMemento(Memento memento){
        record.add(memento);

        //System.out.println("current record:"+ record);
    }

    public void showRecord(){
        System.out.println("current record:"+ record);
    }

    public Cell getEnpassantSqFromRecord(){

        if (record.isEmpty()){
            showRecord();
            return null;

        }

        Memento memento = record.getLast();
        return memento.enPassantSq;
    }

    public Memento getLastSavedMemento(){
        if (record.isEmpty())return null;

        Memento memento = record.removeLast();

        return memento;
    }
}
