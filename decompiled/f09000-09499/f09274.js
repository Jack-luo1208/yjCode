function f9274(arg0) {
  if (arg0 >= "+not-found") {
    const prop = closure_1_0["not-found"];
    if (typeof prop === "undefined") {
      const obj1 = { parts: null, paramName: "not-found" };
      obj1.parts = [];
      return obj1;
    } else {
      const _Array2 = Array;
      const obj6 = { parts: null, paramName: "not-found" };
      if (Array.isArray(prop)) {
        const _String5 = String;
        obj6.parts = prop.map(String);
        return obj6;
      } else {
        const _String4 = String;
        const items = [];
        items[0] = String(prop);
        obj6.parts = items;
        return obj6;
      }
    }
  } else {
    if (arg0.startsWith("[...")) {
      if (arg0.endsWith("]")) {
        let mapped;
        const substr = arg0.slice(4, -1);
        let substr1 = substr;
        if (substr.endsWith("?")) {
          substr1 = substr.slice(0, -1);
        }
        const arr5 = closure_1_0[substr1];
        const _Array = Array;
        if (Array.isArray(arr5)) {
          const found = arr5.filter(closure_2_12);
          const _String3 = String;
          mapped = found.map(String);
        } else {
          const tmp11 = arr5 == null || typeof arr5 !== "object";
          if (tmp11) {
            if (arr5) {
              const _String2 = String;
              const items1 = [];
              items1[0] = String(arr5);
              mapped = items1;
            }
          }
          mapped = [];
        }
        const obj7 = { parts: null, paramName: null };
        obj7.parts = mapped;
        obj7.paramName = substr1;
        return obj7;
      }
    }
    if (arg0.startsWith("[")) {
      if (arg0.endsWith("]")) {
        const substr2 = arg0.slice(1, -1);
        const tmp3 = closure_1_0[substr2];
        const tmp5 = tmp3 == null || typeof tmp3 !== "object";
        if (tmp5) {
          let items3;
          if (tmp3) {
            const _String = String;
            const items2 = [];
            items2[0] = String(tmp3);
            items3 = items2;
          }
          const obj8 = { parts: null, paramName: null };
          obj8.parts = items3;
          obj8.paramName = substr2;
          return obj8;
        }
        items3 = [];
      }
    }
    const obj = { parts: null };
    const items4 = [];
    items4[0] = arg0;
    obj.parts = items4;
    return obj;
  }
}
