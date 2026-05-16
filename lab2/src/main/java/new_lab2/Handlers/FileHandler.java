/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package new_lab2.Handlers;

import new_lab2.MissionObjects.Mission;

/**
 *
 * @author Ирина
 */
public interface FileHandler {
    public FileHandler setNext(FileHandler nextHandler);
    public Mission handleFile(String filePath) throws Exception;
}
