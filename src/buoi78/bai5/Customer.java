package buoi78.bai5;

public class Customer {
    private String name;
    private boolean member = false;
    private String memberType;

    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isMember() {
        return member;
    }

    public void setMember(boolean member) {
        this.member = member;
        if (!member) {
            this.memberType = null;
        }
    }

    public String getMemberType() {
        return memberType;
    }

    public void setMemberType(String type) {
        this.memberType = type;
        if (type != null) {
            this.member = true;
        }
    }

    @Override
    public String toString() {
        return "Customer[name=" + name + ",member=" + member + ",memberType=" + memberType + "]";
    }
}
