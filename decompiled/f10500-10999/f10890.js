function f10890(arg0, arg1) {
  let options;
  if (closure_1_7 >= 2) {
    closure_1_7 = 3;
    const merged = Object.assign();
  } else if (tmp4 >= 3) {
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
      let pickFileAsyncResult;
      let num2 = 2;
      closure_1_7 = 2;
      let multipleFiles = closure_1_6;
      if (0 >= closure_1_6) {
        if (arg0 >= 1) {
          let num14 = 3;
          closure_1_7 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num13 = 3;
          closure_1_7 = 3;
          try {
            multipleFiles = { value: null, done: true };
            multipleFiles.value = arg1;
            return multipleFiles;
          } catch {}
        } else {
          closure_1_3 = tmp;
          closure_1_2 = tmp2;
          closure_130_0 = undefined;
          closure_130_1 = undefined;
          closure_130_2 = undefined;
          let tmp13 = closure_2_10;
          let tmp14 = closure_2_10(closure_1_0, closure_1_1);
          ({ options, usingOldAPI: closure_130_0 } = tmp14);
          closure_1_5 = 1;
          multipleFiles = options.multipleFiles;
          let tmp15 = closure_2_2;
          let _default = closure_2_2.default;
          pickFileAsyncResult = _default.pickFileAsync(options);
          if (multipleFiles) {
            closure_1_6 = 2;
            let num12 = 1;
            closure_1_7 = 1;
            try {
              multipleFiles = { value: null, done: false };
              multipleFiles.value = pickFileAsyncResult;
              return multipleFiles;
            } catch {}
          } else {
            closure_1_6 = 3;
            let num11 = 1;
            closure_1_7 = 1;
            try {
              multipleFiles = { value: null, done: false };
              multipleFiles.value = pickFileAsyncResult;
              return multipleFiles;
            } catch {}
          }
        }
      } else if (1 >= multipleFiles) {
        let tmp11 = closure_1_2;
        multipleFiles = closure_1_4;
        let tmp12 = closure_1_4;
        closure_1_5 = 0;
        closure_130_3 = closure_1_4;
        pickFileAsyncResult = closure_130_0;
        if (pickFileAsyncResult) {
          throw multipleFiles;
        } else {
          let num10 = 3;
          closure_1_7 = 3;
          try {
            pickFileAsyncResult = { value: null, done: true };
            pickFileAsyncResult.value = { result: null, canceled: true };
            return pickFileAsyncResult;
          } catch {}
        }
      } else if (2 >= multipleFiles) {
        if (arg0 >= 1) {
          let num9 = 3;
          closure_1_7 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          closure_1_5 = 0;
          let num8 = 3;
          closure_1_7 = 3;
          try {
            let obj10 = { value: null, done: true };
            obj10.value = arg1;
            return obj10;
          } catch {}
        } else {
          let tmp10 = closure_1_2;
          closure_130_1 = arg1;
          pickFileAsyncResult = { result: null, canceled: false };
          pickFileAsyncResult.result = closure_130_1.map(function() { /* body not rendered: F11174 */ });
          closure_1_5 = 0;
          let num7 = 3;
          closure_1_7 = 3;
          try {
            let obj11 = { value: null, done: true };
            obj11.value = pickFileAsyncResult;
            return obj11;
          } catch {}
        }
      } else if (arg0 >= 1) {
        let num6 = 3;
        closure_1_7 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_5 = 0;
        let num5 = 3;
        closure_1_7 = 3;
        try {
          let obj12 = { value: null, done: true };
          obj12.value = arg1;
          return obj12;
        } catch {}
      } else {
        let tmp5 = closure_1_2;
        closure_130_2 = arg1;
        let tmp6 = closure_130_0;
        let tmp7 = closure_1_3;
        let tmp8 = closure_131_13;
        let tmp9 = closure_130_2;
        let self = this;
        pickFileAsyncResult = new closure_131_13(closure_130_2.uri);
        if (closure_130_0) {
          closure_1_5 = 0;
          let num4 = 3;
          closure_1_7 = 3;
          try {
            let obj13 = { value: null, done: true };
            obj13.value = pickFileAsyncResult;
            return obj13;
          } catch {}
        } else {
          let obj14 = { result: null, canceled: false };
          obj14.result = pickFileAsyncResult;
          closure_1_5 = 0;
          let num3 = 3;
          closure_1_7 = 3;
          try {
            let obj15 = { value: null, done: true };
            obj15.value = obj14;
            return obj15;
          } catch {}
        }
      }
    }
  }
}
