class Solution {
public:
    string decodeString(string s) {
        int n=s.size();
        stack<string>st;
        string curNum="0",curString="";

      
        
        for(int i=0;i<n;i++){
           if(s[i]=='['){
                st.push(curString);
                st.push(curNum);
                curString="";
                curNum="0";
           }
           else if(s[i]==']'){
                string num=st.top();st.pop();
                string prevString=st.top();st.pop();
                
                // Repeat the current string based on the number
                string decodedString = "";
                int repeatCount = stoi(num);
                for (int j = 0; j < repeatCount; j++) {
                    decodedString += curString;
                }
                // Concatenate with the previous string
                curString = prevString + decodedString;
           }
           else if(isdigit(s[i])){
                curNum=to_string(stoi(curNum)*10 + s[i]-'0');
           }
           else{
                curString+=s[i];
           }
        }
        return curString;
        
    }
};
//2[abc]3[cd]ef
// 2      [abc
//
