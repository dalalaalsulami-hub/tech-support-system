package com.dalal.ticketsystem.domain;
// كلاس للتكت حقت الدعم الفني
public class Ticket {
    private int id;// فيها رقم التكت بيكون تلقائي
    private String title;// عنوان التكت يحدده المستخدم
    private Category category;// تصنيف التكت وش نوعيتها ( ثابت انشئته بكلاس ثاني فيه تصانيف التكتات )
    private String description;// وصف للتكت يدخله المستخدم
    private Status status;// حالة التكت كلاس ثابت
    private Priority priority;// اهمية التكت واستعجالها كلاس ثابت
    private int requesterId; // رقم اي دي الشخص اللي فتح التكت
    private Integer agentID;// اي دي موظف الاي تي الي ماسكها

    public Ticket(String title, Category category, String discription, int requesterId) {
        this.title = title;
        this.category = category;
        this.description = discription;
        this.requesterId = requesterId;
        this.status=Status.OPEN;// اي تكت يخلي حالتها الاول مفتوحه
        this.priority=Priority.MEDIUM;// اي تكت يكون الديفولت حقها ميديم
        this.agentID=null;// اول ما ترفع التكت ماهي تحت اسم موظف معين
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public int getRequesterId() {
        return requesterId;
    }

    public void setRequesterId(int requesterId) {
        this.requesterId = requesterId;
    }

    public Integer getAgentID() {
        return agentID;
    }

    public void setAgentID(Integer agentID) {
        this.agentID = agentID;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category=" + category +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", priority=" + priority +
                ", requesterId=" + requesterId +
                ", agentID=" + agentID +
                '}';
    }
}

