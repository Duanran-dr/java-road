package com.dr.extend_.exercise;

public class Computer {
    private String cpu;//cpu型号
    private int memory;//内存
    private int disk;//硬盘

    public Computer(String cpu, int memory, int disk) {
        this.cpu = cpu;
        this.memory = memory;
        this.disk = disk;
    }
    //返回Computer的详细信息
    public String getDetail(){
        return "cpu:" + cpu + " memory:" + memory + " disk:" + disk;//返回字符串类型
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public int getMemory() {
        return memory;
    }

    public void setMemory(int memory) {
        this.memory = memory;
    }

    public int getDisk() {
        return disk;
    }

    public void setDisk(int disk) {
        this.disk = disk;
    }
}
