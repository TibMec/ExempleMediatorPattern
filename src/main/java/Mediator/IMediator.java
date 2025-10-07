package Mediator;

import Components.IComponent;

import javax.swing.*;
import java.awt.*;

public interface IMediator {
    void addNewNote(Note note);
    void deleteNote();
    void getInfoFromList(Note note);
    void saveChanges();
    void markNote();
    void clear();
    void sendToFilter(ListModel listModel);
    void setElementsList(ListModel list);
    void registerComponent(IComponent component);
    void hideElements(boolean flag);
    void createGUI();
}
