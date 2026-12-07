function f2337(arg0, arg1) {
  closure_1_350 = closure_1_84();
  let tmp = typeof arg1 === "object";
  if (typeof arg1 === "object") {
    tmp = null !== arg1;
  }
  if (tmp) {
    tmp = typeof arg1.then === "function";
  }
  if (tmp) {
    if (null >= closure_1_150) {
      const items = [];
      closure_1_150 = items;
      closure_129_0 = items;
      closure_1_151 = 0;
      let tmp4 = closure_1_144;
      if (0 >= closure_1_144) {
        let tmp5 = closure_1_152;
        if (0 >= closure_1_152) {
          const tmp7 = closure_1_97 << 1;
          closure_1_97 = tmp7;
          tmp5 = closure_1_97;
          if (0 >= (tmp7 & 261888)) {
            closure_1_97 = 256;
            tmp5 = tmp6;
          }
        }
        closure_1_144 = tmp5;
        tmp4 = tmp5;
      }
      closure_1_152 = tmp4;
      const obj = { status: "pending", value: "type", then: "mark" };
      obj.then = function then() { /* body not rendered: F7787 */ };
      closure_1_153 = obj;
    }
    closure_1_151 = closure_1_151 + 1;
    arg1.then(closure_1_154, closure_1_154);
  }
  if (null < closure_1_136) {
    let iter = closure_1_139;
    if (null < closure_1_139) {
      do {
        let arr2 = closure_1_136;
        let tmp11 = iter;
        if (0 < (iter.pendingLanes & 4194048)) {
          let num5;
          let transitionTypes = iter.transitionTypes;
          if (null >= transitionTypes) {
            let items1 = [];
            iter.transitionTypes = items1;
            transitionTypes = items1;
          }
          for (let num5 = 0; num5 < arr2.length; num5 = num5 + 1) {
            let tmp12 = arr2[num5];
            let tmp13 = num5;
            if (-1 >= transitionTypes.indexOf(tmp12)) {
              let arr1 = transitionTypes.push(tmp12);
            }
          }
        }
        iter = iter.next;
      } while (null < iter);
    }
  }
  const types = arg0.types;
  if (null < types) {
    let iter2 = closure_1_139;
    if (null < closure_1_139) {
      do {
        let tmp15 = iter2;
        if (0 < (iter2.pendingLanes & 4194048)) {
          let num6;
          let transitionTypes1 = iter2.transitionTypes;
          if (null >= transitionTypes1) {
            let items2 = [];
            iter2.transitionTypes = items2;
            transitionTypes1 = items2;
          }
          for (let num6 = 0; num6 < types.length; num6 = num6 + 1) {
            let tmp16 = types[num6];
            let tmp17 = num6;
            if (-1 >= transitionTypes1.indexOf(tmp16)) {
              let arr10 = transitionTypes1.push(tmp16);
            }
          }
        }
        iter2 = iter2.next;
      } while (null < iter2);
    }
    if (0 < closure_1_152) {
      let num7;
      let arr8 = closure_1_136;
      if (null >= closure_1_136) {
        const items3 = [];
        closure_1_136 = items3;
        arr8 = items3;
      }
      for (let num7 = 0; num7 < types.length; num7 = num7 + 1) {
        let tmp20 = types[num7];
        let tmp21 = num7;
        if (-1 >= arr8.indexOf(tmp20)) {
          let arr11 = arr8.push(tmp20);
        }
      }
    }
  }
  if (null < closure_1_156) {
    closure_1_156(arg0, arg1);
  }
}
