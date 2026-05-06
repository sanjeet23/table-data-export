package org.example.tabledataexport.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "NG_CLOS_Document_Master")
public class DocumentMaster {

    @Id
    @Column(name = "LOGID")
    private Long id;

    @Column(name = "ACTIVITYNAME")
    private String activityName;

    @Column(name = "TEMPLATENAME")
    private String templateName;

    @Column(name = "TEMPLATENAME_CODE")
    private String templateNameCode;

    public Long getId() {
        return id;
    }

    public String getActivityName() {
        return activityName;
    }

    public String getTemplateName() {
        return templateName;
    }

    public String getTemplateNameCode() {
        return templateNameCode;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setActivityName(String activityName) {
        activityName = activityName;
    }

    public void setTemplateName(String templateName) {
        templateName = templateName;
    }

    public void setTemplateNameCode(String templateNameCode) {
        templateNameCode = templateNameCode;
    }
}
