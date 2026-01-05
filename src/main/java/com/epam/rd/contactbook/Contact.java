package com.epam.rd.contactbook;

public class Contact {
    private String contactName;
    private String phoneNumber;

    private final ContactInfo[] eMails= new ContactInfo[3];
    private final ContactInfo[] socialMedia= new ContactInfo[5];

    public Contact(String contactName) {
        this.contactName=contactName;
    }

    public void rename(String newName) {
        if(contactName!=null &&  newName!=null && !newName.equals("")){
            contactName = newName;
        }
    }

    public Email addEmail(String localPart, String domain) {
        Email email = new Email( "Email",localPart+"@"+domain);
        boolean added = AddEmailToArray(email);
        System.out.println(email.getClass());
        return added ? email : null;
    }

    public Email addEpamEmail(String firstname, String lastname) {
        Email epamEmail = new Email("Epam Email",firstname+"_"+lastname+"@epam.com" ){
            @Override
            public String getValue() {
                return firstname + "_" + lastname + "@epam.com";
            }
        };
        boolean added = AddEmailToArray(epamEmail);
        return added ? epamEmail : null;
    }

    private boolean AddEmailToArray(Email email) {
        for (int i = 0; i < eMails.length; i++) {
            if (eMails[i] == null) {
                eMails[i] = email;
                return true;
            }
        }
        return false;
    }

    public ContactInfo addPhoneNumber(int code, String number) {
        if(phoneNumber==null){

            phoneNumber = "+" + code + " " + number;

            return new ContactInfo() {
                @Override
                public String getTitle() {
                    return "Tel";
                }

                @Override
                public String getValue() {
                    return phoneNumber;
                }
            };
        }

       return null;
    }

    public Social addTwitter(String twitterId) {
        Social socialM = new Social("Twitter", twitterId);
        boolean added = addSocialToArray(socialM);
        return added ? socialM : null;
    }

    public Social addInstagram(String instagramId) {
        Social socialM = new Social("Instagram", instagramId);
        boolean added = addSocialToArray(socialM);
        return added ? socialM : null;
    }

    public Social addSocialMedia(String title, String id) {
        Social socialM = new Social(title,id);
        boolean added = addSocialToArray(socialM);
        return added ? socialM : null;
    }

    private boolean addSocialToArray(Social socialM) {
        for (int i = 0; i < socialMedia.length; i++) {
            if (socialMedia[i] == null) {
                socialMedia[i] = socialM;
                return true;
            }
        }
        return false;
    }

    public ContactInfo[] getInfo() {
        int count = 1;
        if (phoneNumber != null) count++;
        for(ContactInfo email: eMails){
            if(email!=null) count++;
        }
        for(ContactInfo social: socialMedia){
            if(social!=null) count++;
        }

        ContactInfo[] allInfo = new ContactInfo[count];
        int index = 0;


        allInfo[index++] = new NameContactInfo();

        if(phoneNumber!=null){
            allInfo[index++] = new ContactInfo() {
                @Override
                public String getTitle() {
                    return "Tel";
                }

                @Override
                public String getValue() {
                    return phoneNumber;
                }
            };
        }

            for(ContactInfo email : eMails){
                if(email!=null) allInfo[index++] = email;
            }

            for (ContactInfo social : socialMedia){
                if(social!=null) allInfo[index++] = social;
            }

        return allInfo;
    }

    private class NameContactInfo implements ContactInfo{

        @Override
        public String getTitle() {
            return "Name";
        }

        @Override
        public String getValue() {
            return contactName;
        }
    }

    public static class Email implements ContactInfo{

        String title;
        String email;

        public Email(String title, String email) {
            this.title = title;
            this.email = email;
        }


        @Override
        public String getTitle() {
            return title;
        }

        @Override
        public String getValue() {
            return email;
        }
    }

    public static class Social implements ContactInfo{

        private final String title;
        private final String value;

        public Social(String title, String value) {
            this.title = title;
            this.value = value;
        }

        @Override
        public String getTitle() {
            return title;
        }

        @Override
        public String getValue() {
            return value;
        }
    }

}
