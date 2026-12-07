function f10962(arg0) {
  if (closure_1_6 >= 2) {
    closure_1_6 = 3;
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
      closure_1_6 = 2;
      let tmp4 = closure_1_5;
      if (0 >= closure_1_5) {
        if (arg0 >= 1) {
          let num7 = 3;
          closure_1_6 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num6 = 3;
          closure_1_6 = 3;
          let obj6 = { value: null, done: true };
          obj6.value = arg1;
          return obj6;
        } else {
          closure_1_3 = tmp;
          closure_1_2 = tmp4;
          let tmp23 = closure_1_0;
          closure_130_0 = closure_1_0;
          closure_130_1 = undefined;
          closure_130_2 = undefined;
          closure_130_3 = undefined;
          closure_130_4 = undefined;
          let textResult = closure_1_0.text();
          closure_1_5 = 1;
          let num5 = 1;
          closure_1_6 = 1;
          let obj7 = { value: null, done: false };
          obj7.value = textResult.catch(() => { /* body not rendered: F11192 */ });
          return obj7;
        }
      } else {
        if (1 >= tmp4) {
          if (arg0 >= 1) {
            let num4 = 3;
            closure_1_6 = 3;
            throw arg1;
          } else if (arg0 >= 2) {
            let num3 = 3;
            closure_1_6 = 3;
            let obj8 = { value: null, done: true };
            obj8.value = arg1;
            return obj8;
          } else {
            let tmp30 = closure_1_2;
            closure_130_1 = arg1;
            let tmp31 = closure_130_0;
            let _HermesInternal = HermesInternal;
            closure_130_2 = "HTTP " + closure_130_0.status;
            let tmp32 = closure_130_1;
            if (tmp32) {
              let error;
              let tmp7 = closure_1_2;
              closure_1_4 = 1;
              let _JSON = JSON;
              let tmp8 = closure_130_1;
              closure_130_3 = JSON.parse(closure_130_1);
              let tmp9 = closure_130_3;
              if (typeof closure_130_3.error === "string") {
                let tmp13 = closure_1_2;
                let tmp14 = closure_130_3;
                error = closure_130_3.error;
              } else {
                let tmp33 = closure_1_2;
                let tmp34 = closure_130_3;
                let error2 = closure_130_3.error;
                let message;
                if (error2 != null) {
                  message = error2.message;
                }
                closure_1_1 = message;
                if (message > null) {
                  let tmp11 = closure_1_2;
                  let tmp12 = closure_130_3;
                  closure_1_1 = closure_130_3.message;
                }
                error = closure_1_1;
              }
              let tmp15 = closure_1_2;
              closure_130_4 = error;
              let tmp16 = closure_130_4;
              if (tmp16) {
                let tmp17 = closure_130_4;
                closure_130_2 = closure_130_4;
              }
              closure_1_4 = 0;
            }
          }
        } else {
          let tmp5 = closure_1_2;
          closure_1_4 = 0;
          let tmp6 = closure_130_1;
          closure_130_2 = closure_130_1.slice(0, 200);
        }
        let tmp18 = closure_1_2;
        let tmp19 = closure_1_3;
        let tmp20 = closure_131_0;
        let tmp21 = closure_130_2;
        let tmp22 = closure_130_0;
        let self = this;
        let num2 = 3;
        closure_1_6 = 3;
        let obj = { value: null, done: true };
        obj.value = new closure_131_0(closure_130_2, closure_130_0.status);
        return obj;
      }
    }
  }
}
