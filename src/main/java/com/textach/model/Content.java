package com.textach.model;
import java.sql.Timestamp;

public class Content {
	private int id;
    private String title;
    private String description;
    private String imageUrl;
    private Integer createdBy;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public int getId() 
    { 
    	return id; 
    	}
    public void setId(int id) 
    { 
    	this.id = id; 
    	}
    public String getTitle() 
    { 
    	return title; 
    }
    public void setTitle(String title) 
    { 
    	this.title = title; 
    }
    public String getDescription() 
    { 
    	return description; 
    	}
    public void setDescription(String description) 
    { 
    	this.description = description; 
    }
    public String getImageUrl() 
    { 
    	return imageUrl; 
    	}
    public void setImageUrl(String imageUrl) 
    { 
    	this.imageUrl = imageUrl; 
    	}
    public Integer getCreatedBy() 
    { 
    	return createdBy; 
    }
    public void setCreatedBy(Integer createdBy) 
    { 
    	this.createdBy = createdBy; 
    }
    public java.sql.Timestamp getCreatedAt() 
    { 
    	return createdAt; 
    }
    public void setCreatedAt(java.sql.Timestamp createdAt) 
    { 
    	this.createdAt = createdAt; 
    }
    public java.sql.Timestamp getUpdatedAt() 
    { 
    	return updatedAt; 
    }
    public void setUpdatedAt(java.sql.Timestamp updatedAt) 
    { 
    	this.updatedAt = updatedAt; 
    }

}
