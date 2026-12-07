function dispatchException(arg0) {
  const self = this;
  if (self.done) {
    throw arg0;
  } else {
    let diff = self.tryEntries.length - 1;
    if (0 <= diff) {
      const completion = tmp3.completion;
      while (self.tryEntries[diff].tryLoc < "root") {
        if (tmp3.tryLoc <= self.prev) {
          let tmp10 = closure_1_1;
          let call2 = closure_1_1.call;
          let tmp5 = tmp == call2 ? tmp10("catchLoc") : call2(tmp3, "catchLoc");
          let call = tmp10.call;
          let tmp6 = tmp == call ? tmp10("finallyLoc") : call(tmp3, "finallyLoc");
          if (tmp5) {
            if (tmp6) {
              if (self.prev < tmp3.catchLoc) {
                let str8 = "throw";
                completion.type = "throw";
                completion.arg = arg0;
                self.next = tmp3.catchLoc;
                let str9 = "next";
                self.method = "next";
                self.arg = undefined;
                let flag3 = true;
                return true;
              } else if (self.prev < tmp3.finallyLoc) {
                let str7 = "throw";
                completion.type = "throw";
                completion.arg = arg0;
                self.next = tmp3.finallyLoc;
                let flag2 = false;
                return false;
              }
            }
          }
          if (tmp5) {
            if (self.prev < tmp3.catchLoc) {
              let str5 = "throw";
              completion.type = "throw";
              completion.arg = arg0;
              self.next = tmp3.catchLoc;
              let str6 = "next";
              self.method = "next";
              self.arg = undefined;
              let flag = true;
              return true;
            }
          } else if (tmp6) {
            if (self.prev < tmp3.finallyLoc) {
              let str12 = "throw";
              completion.type = "throw";
              completion.arg = arg0;
              self.next = tmp3.finallyLoc;
              let flag5 = false;
              return false;
            }
          } else {
            let tmp7 = globalThis;
            let _Error = Error;
            let self2 = this;
            let str4 = "try statement without catch or finally";
            let self3 = this;
            let error = new Error("try statement without catch or finally");
            let tmp9 = error;
            throw error;
          }
        }
        diff = diff - 1;
      }
      completion.type = "throw";
      completion.arg = arg0;
      self.next = "end";
      return false;
    }
  }
}
