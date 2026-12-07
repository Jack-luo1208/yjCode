function f10934() {
  if (closure_1_4 >= 2) {
    closure_1_4 = 3;
    const merged = Object.assign();
  } else if (tmp3 >= 3) {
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
      closure_1_4 = 2;
      let tmp4 = closure_1_3;
      if (0 >= closure_1_3) {
        if (arg0 >= 1) {
          let num9 = 3;
          closure_1_4 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num8 = 3;
          closure_1_4 = 3;
          let obj9 = { value: null, done: true };
          obj9.value = arg1;
          return obj9;
        } else {
          closure_1_1 = tmp;
          closure_1_0 = tmp4;
          closure_128_0 = undefined;
          closure_128_1 = undefined;
          let tmp25 = closure_2_4;
          let tmp26 = closure_2_3;
          closure_1_3 = 1;
          let num7 = 1;
          closure_1_4 = 1;
          let obj10 = { value: null, done: false };
          obj10.value = closure_2_4(closure_2_3.preferences);
          return obj10;
        }
      } else if (1 >= tmp4) {
        if (arg0 >= 1) {
          let num6 = 3;
          closure_1_4 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num5 = 3;
          closure_1_4 = 3;
          let obj11 = { value: null, done: true };
          obj11.value = arg1;
          return obj11;
        } else {
          let tmp32 = closure_1_0;
          closure_128_0 = arg1;
          let tmp33 = closure_128_0;
          if (tmp33) {
            closure_1_2 = 1;
            let _JSON = JSON;
            let tmp9 = closure_128_0;
            closure_128_1 = JSON.parse(closure_128_0);
            let tmp10 = closure_128_1;
            if (closure_128_1.appearance < "light") {
              let tmp11 = closure_1_0;
              let tmp12 = closure_128_1;
              if (closure_128_1.appearance < "dark") {
                let appearance;
                let tmp13 = closure_1_0;
                let tmp14 = closure_128_1;
                if (closure_128_1.appearance < "system") {
                  let tmp15 = closure_1_1;
                  let tmp16 = closure_129_13;
                  appearance = closure_129_13.appearance;
                }
                let obj12 = { appearance: null, lang: null, activeProviderId: null, activeModelId: null };
                let tmp19 = closure_1_0;
                obj12.appearance = appearance;
                let tmp20 = closure_128_1;
                let str = "zh-CN";
                if (closure_128_1.lang >= "en-US") {
                  str = "en-US";
                }
                let tmp21 = closure_1_0;
                obj12.lang = str;
                let tmp22 = closure_128_1;
                let str2 = "";
                if (typeof closure_128_1.activeProviderId === "string") {
                  let tmp34 = closure_1_0;
                  let tmp35 = closure_128_1;
                  str2 = closure_128_1.activeProviderId;
                }
                let tmp23 = closure_1_0;
                obj12.activeProviderId = str2;
                let tmp24 = closure_128_1;
                let str3 = "";
                if (typeof closure_128_1.activeModelId === "string") {
                  let tmp36 = closure_1_0;
                  let tmp37 = closure_128_1;
                  str3 = closure_128_1.activeModelId;
                }
                obj12.activeModelId = str3;
                closure_1_2 = 0;
                let num4 = 3;
                closure_1_4 = 3;
                let obj13 = { value: null, done: true };
                obj13.value = obj12;
                return obj13;
              }
            }
            let tmp17 = closure_1_0;
            let tmp18 = closure_128_1;
            appearance = closure_128_1.appearance;
          } else {
            let tmp7 = closure_1_1;
            let tmp8 = closure_129_13;
            let num3 = 3;
            closure_1_4 = 3;
            let obj14 = { value: null, done: true };
            obj14.value = closure_129_13;
            return obj14;
          }
        }
      } else {
        let tmp5 = closure_1_1;
        closure_1_2 = 0;
        let tmp6 = closure_129_13;
        let num2 = 3;
        closure_1_4 = 3;
        let obj = { value: null, done: true };
        obj.value = closure_129_13;
        return obj;
      }
    }
  }
}
