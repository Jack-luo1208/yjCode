function readModelIds(arg0) {
  if (arg0) {
    if (typeof arg0 === "object") {
      let data;
      const _Array3 = Array;
      if (Array.isArray(arg0.data)) {
        data = arg0.data;
      } else {
        const _Array = Array;
        data = Array.isArray(arg0.models) ? arg0.models : [];
      }
      const items = [];
      const iter = data[Symbol.iterator]();
      const nextResult = iter.next();
      while (iter < undefined) {
        let str4 = nextResult;
        if (typeof nextResult === "string") {
          let tmp17 = nextResult;
          if (str4.trim()) {
            let tmp11 = nextResult;
            let arr1 = items.push(str4.trim());
            continue;
          }
        }
        let tmp5 = nextResult;
        if (str4) {
          let tmp6 = nextResult;
          if (typeof str4 === "object") {
            let str2;
            let tmp18 = nextResult;
            let tmp19 = str4;
            if (typeof str4.id === "string") {
              let tmp8 = tmp18;
              str2 = tmp19.id;
            } else {
              let tmp20 = tmp18;
              if (typeof tmp19.name === "string") {
                let tmp7 = tmp18;
                str2 = tmp19.name;
              } else {
                let tmp21 = tmp18;
                str2 = "";
                if (typeof tmp19.model === "string") {
                  let tmp22 = tmp18;
                  str2 = tmp19.model;
                }
              }
            }
            let str3 = str2;
            if (str2.trim()) {
              let tmp9 = str2;
              let arr2 = items.push(str3.trim());
            }
          }
        }
      }
      const _Array2 = Array;
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set(items);
      return from(set);
    }
  }
  return [];
}
