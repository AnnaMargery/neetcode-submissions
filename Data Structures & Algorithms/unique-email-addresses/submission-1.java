class Solution {
    public int numUniqueEmails(String[] emails) {
        if (emails == null || emails.length == 0)
            return 0;
        // @ - local name @ domain name

        // '.' in the local name -> mail forwarded to the same email
        //"alice.z@neetcode.io" and "alicez@neetcode.io"- THE SAME

        // '+' in the local name -> everything after the first '+' is ignored- DOES NOT APPLY TO
        // DOMAIN NAME
        // "m.y+name@email.com" will be forwarded to "my@email.com". It is possible to use both of
        // these  rules at the same time -> dot just replace dot with "".

        Set<String> unique = new HashSet<>();

        for (String e : emails) {
            String[] parts = e.split("@");
            String local = parts[0];
            String domain = parts[1];

            local = local.split("\\+")[0];
            local = local.replace(".", "");
            unique.add(local + "@" + domain);
        }
        return unique.size();
    }
}
