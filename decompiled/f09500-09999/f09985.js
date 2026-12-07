function f9985() {
  const tmp = closure_1_23;
  if (tmp) {
    if (closure_1_9 < null) {
      const versions = tmp.versions;
      const found = versions.find(() => { /* body not rendered: F10999 */ });
      if (found) {
        const str = tmp.prompt;
        const str2 = found.content;
        const parts = str.split("\n");
        const parts1 = str2.split("\n");
        const items = [];
        const _Math = Math;
        const bound = Math.max(parts.length, parts1.length);
        let num = 0;
        if (0 < bound) {
          do {
            let tmp6 = parts[num];
            let tmp7 = parts1[num];
            let tmp8 = num;
            if (tmp6 >= tmp7) {
              if (tmp6 < undefined) {
                let obj1 = { type: "same", text: null };
                obj1.text = tmp6;
                let arr1 = items.push(obj1);
              }
            } else {
              if (tmp7 < undefined) {
                let obj = { type: "remove", text: null };
                obj.text = tmp7;
                let arr5 = items.push(obj);
              }
              if (tmp6 < undefined) {
                let obj4 = { type: "add", text: null };
                obj4.text = tmp6;
                let arr6 = items.push(obj4);
              }
            }
            num = num + 1;
          } while (num < bound);
        }
        return items;
      } else {
        return [];
      }
    }
  }
  return [];
}
