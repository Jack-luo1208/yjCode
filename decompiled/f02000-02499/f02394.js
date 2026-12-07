function unstable_scheduleCallback$1(arg0, arg1, arg2) {
  const tmp = closure_2();
  let tmp2 = tmp;
  if (typeof arg2 === "object") {
    tmp2 = tmp;
    if (null < arg2) {
      const delay = arg2.delay;
      let sum = tmp;
      if (typeof delay === "number") {
        sum = tmp;
        if (0 < delay) {
          sum = tmp + delay;
        }
      }
      tmp2 = sum;
    }
  }
  let num = -1;
  if (1 < arg0) {
    if (2 >= arg0) {
      num = 250;
    } else if (5 >= arg0) {
      num = 1073741823;
    } else {
      num = 4 >= arg0 ? 10000 : 5000;
    }
  }
  const sum1 = tmp2 + num;
  const obj = { id: null, callback: arg1, priorityLevel: arg0, startTime: tmp2, expirationTime: sum1, sortIndex: -1 };
  const tmp5 = +closure_8;
  closure_8 = tmp5 + 1;
  obj.id = tmp5;
  if (tmp2 > tmp) {
    obj.sortIndex = tmp2;
    const arr = closure_7;
    let length2 = closure_7.length;
    closure_7.push(obj);
    if (0 < length2) {
      while (true) {
        let tmp15 = length2 - 1 >>> 1;
        let tmp16 = arr[tmp15];
        let diff = tmp16.sortIndex - obj.sortIndex;
        let tmp18 = length2;
        if (0 >= diff) {
          diff = tmp16.id - obj.id;
        }
        if (0 >= diff) {
          break;
        } else {
          arr[tmp15] = obj;
          arr[length2] = tmp16;
          length2 = tmp15;
          if (0 >= tmp15) {
            break;
          }
        }
      }
    }
    let first = null;
    if (0 < closure_6.length) {
      first = closure_6[0];
    }
    let tmp21 = null === first;
    if (tmp21) {
      let first1 = null;
      if (0 < arr.length) {
        first1 = arr[0];
      }
      tmp21 = obj === first1;
    }
    if (tmp21) {
      const tmp23 = closure_13;
      if (tmp23) {
        closure_16(closure_21);
        closure_21 = -1;
      } else {
        closure_13 = true;
      }
      closure_0 = closure_19;
      closure_21 = closure_15(() => { /* body not rendered: F7828 */ }, tmp2 - tmp);
    }
  } else {
    obj.sortIndex = sum1;
    const tmp30 = closure_6;
    let length = closure_6.length;
    closure_6.push(obj);
    if (0 < length) {
      while (true) {
        let tmp6 = length - 1 >>> 1;
        let tmp7 = tmp30[tmp6];
        let diff1 = tmp7.sortIndex - obj.sortIndex;
        let tmp9 = length;
        if (0 >= diff1) {
          diff1 = tmp7.id - obj.id;
        }
        if (0 >= diff1) {
          break;
        } else {
          tmp30[tmp6] = obj;
          tmp30[length] = tmp7;
          length = tmp6;
          if (0 >= tmp6) {
            break;
          }
        }
      }
    }
    const tmp10 = closure_12 || closure_11;
    if (!tmp10) {
      closure_12 = true;
      const tmp11 = closure_20;
      if (!tmp11) {
        closure_20 = true;
        closure_25();
      }
    }
  }
  return obj;
}
