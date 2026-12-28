class TimeMap {
    class ValTime {
        String value;
        int timestamp;

        public ValTime() {
            this.value = "";
            this.timestamp = 0;
        } 

        public ValTime(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    Map<String, List<ValTime>> mymap;

    public TimeMap() {
        mymap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<ValTime> currList = mymap.getOrDefault(key, new LinkedList<ValTime>());
        currList.add(new ValTime(value, timestamp));
        mymap.put(key, currList);
    }
    
    public String get(String key, int timestamp) {
        List<ValTime> currList = mymap.getOrDefault(key, new LinkedList<ValTime>());
        String ret = "";
        int latest = timestamp + 1;
        for (ValTime pair : currList) {
            if (pair.timestamp <= timestamp && (latest == timestamp + 1 || pair.timestamp > latest)) {
                latest = pair.timestamp;
                ret = pair.value;
            }
            
            // boolean unseen = (pair.timestamp < timestamp && latest == timestamp + 1);
            // boolean newLatest = (pair.timestamp > latest &&)
        }


        if (latest == timestamp + 1) {
            return "";
        }
        return ret;
        // currList.add(new ValTime(value, timestamp));
        // mymap.put(key, currList);
    }
}
