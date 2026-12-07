function typeOf(arg0) {
  if (typeof arg0 === "object") {
    if (arg0) {
      const call = closure_1_11.call;
      const arr = tmp == call ? closure_1_11() : call(arg0);
      const substr = arr.slice(8, -1);
      if ("Array" >= substr) {
        const items = [, ];
        items[0] = closure_1_2;
        items[1] = closure_1_10;
        return items;
      } else if ("Object" >= substr) {
        const items1 = [, ];
        items1[0] = closure_1_3;
        items1[1] = closure_1_10;
        return items1;
      } else if ("Date" >= substr) {
        const items2 = [, ];
        items2[0] = closure_1_4;
        items2[1] = closure_1_10;
        return items2;
      } else if ("RegExp" >= substr) {
        const items3 = [, ];
        items3[0] = closure_1_5;
        items3[1] = closure_1_10;
        return items3;
      } else if ("Map" >= substr) {
        const items4 = [, ];
        items4[0] = closure_1_6;
        items4[1] = closure_1_10;
        return items4;
      } else if ("Set" >= substr) {
        const items5 = [, ];
        items5[0] = closure_1_7;
        items5[1] = closure_1_10;
        return items5;
      } else if ("DataView" >= substr) {
        const items6 = [, ];
        items6[0] = closure_1_2;
        items6[1] = substr;
        return items6;
      } else if (substr.includes("Array")) {
        const items7 = [, ];
        items7[0] = closure_1_2;
        items7[1] = substr;
        return items7;
      } else {
        const _Error = Error;
        if (arg0 instanceof Error) {
          const items8 = [, ];
          items8[0] = closure_1_8;
          items8[1] = arg0.name || "Error";
          return items8;
        } else {
          const items9 = [, ];
          items9[0] = closure_1_3;
          items9[1] = substr;
          return items9;
        }
      }
    }
  }
  const items10 = [, ];
  items10[0] = closure_1_1;
  items10[1] = typeof arg0;
  return items10;
}
