function f11007(arg0, arg1, arg2) {
  if (closure_1_9 >= 2) {
    closure_1_9 = 3;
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
      let num = 2;
      closure_1_9 = 2;
      let tmp5 = closure_1_8;
      if (0 >= closure_1_8) {
        if (arg0 >= 1) {
          let num10 = 3;
          closure_1_9 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num9 = 3;
          closure_1_9 = 3;
          let obj13 = { value: null, done: true };
          obj13.value = arg1;
          return obj13;
        } else {
          let obj15;
          closure_1_5 = tmp;
          closure_1_4 = tmp2;
          let tmp45 = closure_1_0;
          let tmp46 = closure_1_1;
          closure_132_0 = undefined;
          closure_132_1 = undefined;
          closure_132_2 = undefined;
          closure_132_3 = undefined;
          closure_132_4 = undefined;
          let _AbortController = AbortController;
          let self4 = this;
          let tmp47 = closure_1_2;
          let self3 = this;
          let abortController = new AbortController();
          let tmp49 = abortController;
          closure_132_0 = abortController;
          let _setTimeout = setTimeout;
          closure_132_1 = setTimeout(function() { /* body not rendered: F11205 */ }, 12000);
          closure_1_6 = 1;
          let tmp50 = closure_2_16;
          let _fetch = fetch;
          let _HermesInternal3 = HermesInternal;
          let combined = "" + closure_2_16(closure_1_0) + closure_1_1;
          if (closure_1_2) {
            let obj14 = { authorization: null };
            let _HermesInternal2 = HermesInternal;
            obj14.authorization = "Bearer " + tmp47;
            obj15 = obj14;
          } else {
            obj15 = {};
          }
          let obj16 = { method: "GET", headers: null, signal: null };
          let obj17 = { accept: "application/json" };
          let tmp34 = obj17;
          let tmp35 = obj15;
          let arraySpreadResult = HermesBuiltin.arraySpread(obj17, obj15);
          obj16.headers = obj17;
          obj16.signal = abortController.signal;
          closure_1_8 = 2;
          let num8 = 1;
          closure_1_9 = 1;
          let obj18 = { value: null, done: false };
          obj18.value = _fetch(combined, obj16);
          return obj18;
        }
      } else if (1 >= tmp5) {
        let tmp29 = closure_1_4;
        let tmp30 = closure_1_7;
        let tmp31 = closure_1_7;
        closure_1_6 = 0;
        let _clearTimeout4 = clearTimeout;
        let tmp32 = closure_132_1;
        let clearTimeoutResult = clearTimeout(closure_132_1);
        throw closure_1_7;
      } else if (2 >= tmp5) {
        if (arg0 >= 1) {
          let num7 = 3;
          closure_1_9 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          closure_1_6 = 0;
          let tmp26 = closure_1_4;
          let _clearTimeout3 = clearTimeout;
          let tmp27 = closure_132_1;
          let clearTimeoutResult1 = clearTimeout(closure_132_1);
          let num6 = 3;
          closure_1_9 = 3;
          let obj19 = { value: null, done: true };
          obj19.value = arg1;
          return obj19;
        } else {
          let tmp42 = closure_1_4;
          closure_132_2 = arg1;
          let tmp43 = closure_132_2;
          let tmp44 = closure_1_4;
          if (closure_132_2.ok) {
            closure_132_4 = [];
            let tmp23 = closure_1_5;
            closure_1_6 = 2;
            let tmp24 = closure_133_17;
            closure_1_3 = closure_133_17;
            let tmp25 = closure_132_2;
            closure_1_8 = 4;
            let num5 = 1;
            closure_1_9 = 1;
            let obj20 = { value: null, done: false };
            obj20.value = closure_132_2.json();
            return obj20;
          } else {
            let _Error = Error;
            let tmp17 = closure_132_2;
            let _HermesInternal = HermesInternal;
            let self = this;
            let self2 = this;
            let error = new Error("HTTP " + closure_132_2.status);
            let tmp19 = error;
            closure_132_3 = error;
            let tmp20 = closure_132_3;
            let tmp21 = closure_132_2;
            closure_132_3.status = closure_132_2.status;
            let tmp22 = closure_132_3;
            throw closure_132_3;
          }
        }
      } else {
        if (3 >= tmp5) {
          closure_1_6 = 1;
        } else if (arg0 >= 1) {
          let num3 = 3;
          closure_1_9 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          closure_1_6 = 0;
          let tmp8 = closure_1_4;
          let _clearTimeout = clearTimeout;
          let tmp9 = closure_132_1;
          let clearTimeoutResult2 = clearTimeout(closure_132_1);
          let num2 = 3;
          closure_1_9 = 3;
          let obj = { value: null, done: true };
          obj.value = arg1;
          return obj;
        } else {
          let tmp6 = closure_1_3;
          let tmp7 = closure_1_4;
          closure_132_4 = closure_1_3(arg1);
          closure_1_6 = 1;
        }
        let tmp11 = closure_1_4;
        let obj21 = { status: null, models: null };
        let tmp12 = closure_132_2;
        obj21.status = closure_132_2.status;
        let tmp13 = closure_132_4;
        obj21.models = closure_132_4;
        closure_1_6 = 0;
        let tmp14 = closure_1_4;
        let _clearTimeout2 = clearTimeout;
        let tmp15 = closure_132_1;
        let clearTimeoutResult3 = clearTimeout(closure_132_1);
        let num4 = 3;
        closure_1_9 = 3;
        let obj22 = { value: null, done: true };
        obj22.value = obj21;
        return obj22;
      }
    }
  }
}
