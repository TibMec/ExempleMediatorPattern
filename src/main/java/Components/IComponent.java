package Components;

import Mediator.IMediator;

public interface IComponent {
    void setMediator(IMediator mediator);
    String getName();
}
