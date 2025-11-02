package com.dalal.ticketsystem.domain;
// كلاس يمثل المستخدمين بالنظام مين سواء يوزر عادي ولا ادمن

public class User {
    private int id;// رقم اي دي بيكون تلقائي مستقبلا

    public User(String name, Role role) {
        this.name = name;
        this.role = role;// كلاس من الثوابت يخلينا نحدد وش نوعية المستخدم والصلاحيات اللي بتصير عنده
    }

    private String name;
    private Role role;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", role=" + role +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}


