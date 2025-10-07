
```mermaid
classDiagram
direction BT
class AddButton {
  + AddButton() 
  - IMediator mediator
  + getName() String
  # fireActionPerformed(ActionEvent) void
  + setMediator(IMediator) void
}
class DeleteButton {
  + DeleteButton() 
  - IMediator mediator
  + getName() String
  + setMediator(IMediator) void
  # fireActionPerformed(ActionEvent) void
}
class Editor {
  + Editor() 
  - DeleteButton del
  - SaveButton save
  - TextBox textBox
  - JLabel textLabel
  - JLabel label
  - Filter filter
  - Title title
  - AddButton add
  - JLabel titleLabel
  - List list
  + registerComponent(IComponent) void
  + getInfoFromList(Note) void
  + saveChanges() void
  + createGUI() void
  + sendToFilter(ListModel) void
  + hideElements(boolean) void
  + markNote() void
  + addNewNote(Note) void
  + clear() void
  + deleteNote() void
  + setElementsList(ListModel) void
}
class Filter {
  + Filter() 
  - IMediator mediator
  - ListModel listModel
  + setList(ListModel) void
  + setMediator(IMediator) void
  - searchElements(String) void
  + getName() String
  # processComponentKeyEvent(KeyEvent) void
}
class IComponent {
<<Interface>>
  + setMediator(IMediator) void
  + getName() String
}
class IMediator {
<<Interface>>
  + clear() void
  + hideElements(boolean) void
  + createGUI() void
  + deleteNote() void
  + getInfoFromList(Note) void
  + markNote() void
  + setElementsList(ListModel) void
  + registerComponent(IComponent) void
  + saveChanges() void
  + sendToFilter(ListModel) void
  + addNewNote(Note) void
}
class List {
  + List(DefaultListModel) 
  - DefaultListModel LIST_MODEL
  - IMediator mediator
  + setMediator(IMediator) void
  + getCurrentElement() Note
  + addElement(Note) void
  + deleteElement() void
  + getName() String
}
class Main {
  + Main() 
  + main(String[]) void
}
class Note {
  + Note() 
  - String name
  - String text
  + setText(String) void
  + setName(String) void
  + getText() String
  + toString() String
  + getName() String
}
class SaveButton {
  + SaveButton() 
  - IMediator mediator
  # fireActionPerformed(ActionEvent) void
  + getName() String
  + setMediator(IMediator) void
}
class TextBox {
  + TextBox() 
  - IMediator mediator
  + setMediator(IMediator) void
  # processComponentKeyEvent(KeyEvent) void
  + getName() String
}
class Title {
  + Title() 
  - IMediator mediator
  + getName() String
  # processComponentKeyEvent(KeyEvent) void
  + setMediator(IMediator) void
}

AddButton  ..>  IComponent 
DeleteButton  ..>  IComponent 
Editor  ..>  IMediator 
Filter  ..>  IComponent 
List  ..>  IComponent 
SaveButton  ..>  IComponent 
TextBox  ..>  IComponent 
Title  ..>  IComponent 

```