package com.parking.parkinglot.common;

public class CarPhotoDto {
    private Long id;
    private String filename;
    private String fileType;
    private byte[] fileContent;

    public CarPhotoDto(Long id, String fileType, String filename, byte[] fileContent) {
        this.id = id;
        this.fileType = fileType;
        this.filename = filename;
        this.fileContent = fileContent;
    }

    public String getFilename() {
        return filename;
    }

    public String getFileType() {
        return fileType;
    }

    public byte[] getFileContent() {
        return fileContent;
    }

    public Long getId() {
        return id;
    }

}
