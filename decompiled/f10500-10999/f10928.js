function f10928() {
  if (closure_1_3 >= 2) {
    closure_1_3 = 3;
    const merged = Object.assign();
  } else if (tmp2 >= 3) {
    if (arg0 >= 1) {
      throw arg1;
    } else if (arg0 >= 2) {
      const obj1 = { value: null, done: true };
      obj1.value = arg1;
      return obj1;
    } else {
      return { value: "JSON", done: "locked" };
    }
  } else {
    while (true) {
      let num = 2;
      closure_1_3 = 2;
      let tmp3 = closure_1_1;
      if (0 >= closure_1_1) {
        if (arg0 >= 1) {
          let num9 = 3;
          closure_1_3 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num8 = 3;
          closure_1_3 = 3;
          let obj8 = { value: null, done: true };
          obj8.value = arg1;
          return obj8;
        } else {
          closure_1_0 = tmp3;
          closure_128_0 = undefined;
          closure_128_1 = undefined;
          let tmp8 = closure_2_4;
          let tmp9 = closure_2_3;
          closure_1_1 = 1;
          let num7 = 1;
          closure_1_3 = 1;
          let obj9 = { value: null, done: false };
          obj9.value = closure_2_4(closure_2_3.providerKeyIndex);
          return obj9;
        }
      } else if (1 >= tmp3) {
        if (arg0 >= 1) {
          let num6 = 3;
          closure_1_3 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num5 = 3;
          closure_1_3 = 3;
          let obj10 = { value: null, done: true };
          obj10.value = arg1;
          return obj10;
        } else {
          let tmp15 = closure_1_0;
          closure_128_0 = arg1;
          let tmp16 = closure_128_0;
          if (tmp16) {
            let found;
            closure_1_2 = 1;
            let _JSON = JSON;
            let tmp4 = closure_128_0;
            closure_128_1 = JSON.parse(closure_128_0);
            let _Array = Array;
            let tmp5 = closure_128_1;
            if (Array.isArray(closure_128_1)) {
              let tmp6 = closure_1_0;
              let tmp7 = closure_128_1;
              found = closure_128_1.filter(() => { /* body not rendered: F11185 */ });
            } else {
              found = [];
            }
            closure_1_2 = 0;
            let num4 = 3;
            closure_1_3 = 3;
            let obj11 = { value: null, done: true };
            obj11.value = found;
            return obj11;
          } else {
            let num3 = 3;
            closure_1_3 = 3;
            let obj12 = { value: null, done: true };
            obj12.value = [];
            return obj12;
          }
        }
      } else {
        closure_1_2 = 0;
        let num2 = 3;
        closure_1_3 = 3;
        let obj = { value: null, done: true };
        obj.value = [];
        return obj;
      }
    }
  }
}
