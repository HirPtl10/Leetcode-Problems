class Solution {
    public int minLights(int[] lights) {
        int range = -1;
        boolean isOn[] = new boolean[lights.length];
        int n = lights.length;
        for(int i = 0; i < n; i++) {
            if(range >= 0) range--;
            if(lights[i] == 0 && range == -1) {
                continue;
            } else if(lights[i] <= range) {
                isOn[i] = true;
            } else if(lights[i] > range) {
                isOn[i] = true;
                range = lights[i];
            }
        }
        range = -1;
        for(int i = n - 1; i >= 0; i--) {
            if(range >= 0) range--;
            if(lights[i] == 0 && range == -1) {
                continue;
            } else if(lights[i] <= range) {
                isOn[i] = true;
            } else if(lights[i] > range) {
                isOn[i] = true;
                range = lights[i];
            }
        }

        int ans = 0;

        for(int i = 0; i < n; i++) {
            if(!isOn[i]) {
                ans++;
                i += 2;
            }
        }

        return ans;
    }
}