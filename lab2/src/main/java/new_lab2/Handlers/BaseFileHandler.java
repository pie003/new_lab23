/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.Handlers;

import new_lab2.MissionObjects.Mission;

/**
 *
 * @author Ирина
 */
public abstract class BaseFileHandler implements FileHandler {
    protected FileHandler nextHandler;

    @Override
    public FileHandler setNext(FileHandler nextHandler) {
        this.nextHandler = nextHandler;
        return this;
    }

    @Override
    public Mission handleFile(String filePath) throws Exception {
        if (nextHandler != null) {
            return nextHandler.handleFile(filePath);
        } else {
            throw new UnsupportedOperationException("No handler available for file format");
        }
    }
    
}
