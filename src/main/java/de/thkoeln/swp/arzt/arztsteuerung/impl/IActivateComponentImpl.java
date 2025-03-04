package de.thkoeln.swp.arzt.arztsteuerung.impl;

import de.thkoeln.swp.arzt.componentcontroller.services.CompType;
import de.thkoeln.swp.arzt.componentcontroller.services.IActivateComponent;


public class IActivateComponentImpl implements IActivateComponent {

    @Override
    public CompType getCompType() {
        throw new UnsupportedOperationException("IActivateComponent noch nicht implementiert");
    }

    @Override
    public boolean activateComponent(int userId) {
        throw new UnsupportedOperationException("IActivateComponent noch nicht implementiert");
    }

    @Override
    public boolean deactivateComponent() {
        throw new UnsupportedOperationException("IActivateComponent noch nicht implementiert");
    }

    @Override
    public boolean isActivated() {
        throw new UnsupportedOperationException("IActivateComponent noch nicht implementiert");
    }
}
