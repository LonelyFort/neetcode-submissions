class TimeMap {
public:
    TimeMap() {
        timeMap = {};
    }
    
    void set(string key, string value, int timestamp) {
        pair<int, string> timeVal = {timestamp, value};

        if (timeMap.find(key) == timeMap.end()) {
            vector<pair<int, string>> v = {};
            timeMap.insert({key, v});
        }
        timeMap[key].push_back(timeVal);
    }
    
    string get(string key, int timestamp) {
        vector<pair<int, string>>& valVector = timeMap[key];
        int size = valVector.size();

        int hi = size - 1;
        int lo = 0;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (valVector[mid].first == timestamp) {
                return valVector[mid].second;
            }

            if (valVector[mid].first > timestamp) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return hi >= 0 ? valVector[hi].second : "";
    }
private:
    std::map<string, vector<pair<int, string>>> timeMap;
};
