class TimeMap {
    HashMap<String,TreeMap<Integer,String>> map;
    public TimeMap() {
        
        map = new HashMap<>();


    }
    
    public void set(String key, String value, int timestamp) {
        

        if(!map.containsKey(key)){
            map.put(key , new TreeMap<Integer,String>());
        }

        TreeMap<Integer,String> valMap = map.get(key);
        valMap.put(timestamp,value);

        map.put(key , valMap);

        return ;
        
    }
    
    public String get(String key, int timestamp) {

        if(!map.containsKey(key) ){
            return "";
        }

        TreeMap<Integer,String> valMap = map.get(key);
        Integer valKey = valMap.floorKey(timestamp);

        if(valKey == null){
            return "";
        }

        return valMap.get(valKey);

        
    }
}
