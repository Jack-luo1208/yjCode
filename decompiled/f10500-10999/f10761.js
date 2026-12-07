function f10761(arg0) {
  const tmp2 = closure_1_7;
  if (tmp2 >= 2) {
    closure_1_7 = 3;
    const merged = Object.assign();
  } else {
    try {
      if (tmp3 >= 3) {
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
          let num5 = 2;
          closure_1_7 = 2;
          let tmp6 = closure_1_6;
          if (0 >= closure_1_6) {
            if (arg0 >= 1) {
              let num16 = 3;
              closure_1_7 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              let num15 = 3;
              closure_1_7 = 3;
              try {
                let obj11 = { value: null, done: true };
                obj11.value = arg1;
                return obj11;
              }
            } else {
              closure_1_3 = tmp;
              closure_1_2 = tmp6;
              closure_130_1 = undefined;
              let tmp22 = closure_1_0;
              closure_130_0 = closure_1_0;
              let obj12 = closure_1_1;
              if (closure_1_1 >= undefined) {
                obj12 = {};
              }
              closure_130_1 = obj12;
              closure_130_2 = undefined;
              closure_130_3 = undefined;
              closure_130_4 = undefined;
              closure_1_6 = 1;
              let num14 = 1;
              closure_1_7 = 1;
              try {
                return { value: "params", done: "params" };
              }
            }
          } else if (1 >= tmp6) {
            if (arg0 >= 1) {
              let num13 = 3;
              closure_1_7 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              let num12 = 3;
              closure_1_7 = 3;
              try {
                let obj13 = { value: null, done: true };
                obj13.value = arg1;
                return obj13;
              }
            } else {
              let tmp26 = closure_1_2;
              let tmp27 = closure_1_3;
              let tmp28 = closure_131_1;
              let tmp29 = closure_130_0;
              closure_130_2 = closure_131_1(closure_130_0);
              let _Headers = Headers;
              let tmp30 = closure_130_1;
              let self5 = this;
              let self6 = this;
              let headers = new Headers(closure_130_1.headers);
              let tmp32 = headers;
              closure_130_3 = headers;
              let tmp33 = closure_130_3;
              let result = closure_130_3.set("Accept", "application/json");
              let _fetch = fetch;
              let tmp35 = closure_130_2;
              let obj14 = {};
              let tmp36 = closure_130_1;
              let tmp37 = obj14;
              let arraySpreadResult = HermesBuiltin.arraySpread(obj14, closure_130_1);
              let tmp39 = closure_130_3;
              obj14.headers = closure_130_3;
              closure_1_6 = 2;
              let num19 = 1;
              closure_1_7 = 1;
              try {
                let obj15 = { value: null, done: false };
                obj15.value = tmp40;
                return obj15;
              }
            }
          } else if (2 >= tmp6) {
            if (arg0 >= 1) {
              let num11 = 3;
              closure_1_7 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              let num10 = 3;
              closure_1_7 = 3;
              try {
                let obj16 = { value: null, done: true };
                obj16.value = arg1;
                return obj16;
              }
            } else {
              let tmp14 = closure_1_2;
              closure_130_4 = arg1;
              let tmp15 = closure_130_4;
              let tmp16 = closure_1_2;
              if (closure_130_4.ok) {
                closure_1_5 = 1;
                let tmp20 = closure_130_4;
                closure_1_6 = 4;
                let num9 = 1;
                closure_1_7 = 1;
                try {
                  let obj17 = { value: null, done: false };
                  obj17.value = tmp21;
                  return obj17;
                }
              } else {
                let _Error = Error;
                let tmp17 = closure_130_4;
                let _HermesInternal2 = HermesInternal;
                let self3 = this;
                let self4 = this;
                let error = new Error("Failed to fetch loader data: " + closure_130_4.status);
                let tmp19 = error;
                throw error;
              }
            }
          } else if (3 >= tmp6) {
            let tmp7 = closure_1_2;
            let tmp8 = closure_1_4;
            let tmp9 = closure_1_4;
            closure_1_5 = 0;
            closure_130_5 = closure_1_4;
            try {
              let _HermesInternal = HermesInternal;
              let self = this;
              let self2 = this;
              let tmp101 = new tmp10("Failed to parse loader data: " + tmp11);
              let tmp13 = tmp101;
              throw tmp101;
            }
          } else if (arg0 >= 1) {
            let num8 = 3;
            closure_1_7 = 3;
            throw arg1;
          }
        }
      }
    } catch (e) {
      if (arg0 >= 2) {
        closure_1_5 = 0;
        closure_1_7 = 3;
        try {
          const obj18 = { value: null, done: true };
          obj18.value = arg1;
          return obj18;
        } catch {}
      } else {
        closure_1_5 = 0;
        closure_1_7 = 3;
        try {
          const obj = { value: null, done: true };
          obj.value = arg1;
          return obj;
        } catch {}
      }
    }
  }
}
