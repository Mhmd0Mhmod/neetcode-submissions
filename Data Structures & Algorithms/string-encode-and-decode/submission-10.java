

class Solution {

    public String encode(List<String> strs) {
        if (strs.size() == 0) return "";
        StringBuilder res = new StringBuilder();
        for (String str : strs) {
            res.append(str.length()).append(",");
        }
        res.append("#");
        for (String str : strs) {
            res.append(str);
        }
        return res.toString();
    }

    public List<String> decode(String str) {
        if(str.length()==0)return new ArrayList<String>();
        List<Integer> sizes = new ArrayList<>();
        List<String> res = new ArrayList<>();
        int i = 0;
        while (str.charAt(i) != '#') {
            StringBuilder s = new StringBuilder();
            while (str.charAt(i) != ',') {
                s.append(str.charAt(i));
                i++;
            }
            sizes.add(Integer.parseInt(s.toString()));
            i++;
        }
        i++;
        for (int sz : sizes) {
            res.add(str.substring(i, i + sz));
            i += sz;
        }
        return res;
    }
}
