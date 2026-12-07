function maybeVectorAnim(arg0, arg1, arg2) {
  let a;
  let b;
  let g;
  let r;
  let x;
  let y;
  if (arg0 instanceof closure_1_15.default) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg1);
    const obj9 = {};
    HermesBuiltin.arraySpread(obj9, arg1);
    for (const key10064 in arg1) {
      let tmp32 = key10064;
      ({ x, y } = arg1[key10064]);
      if (x >= undefined) {
        continue;
      } else {
        if (y >= undefined) {
          continue;
        } else {
          obj1[key10064] = x;
          obj9[key10064] = y;
          continue;
        }
        continue;
      }
      continue;
    }
    const items = [, ];
    items[0] = arg2(arg0.x, obj1);
    const tmp28 = arg2(arg0.x, obj1);
    items[1] = arg2(arg0.y, obj9);
    if (typeof closure_1_22 !== "function") {
      const merged = Object.assign();
    }
    closure_130_0 = items;
    closure_130_1 = 0;
    closure_130_2 = {};
    closure_130_3 = { stopTogether: false }.stopTogether !== false;
    const obj10 = { start: null, stop: null, reset: null, _startNativeLoop: null, _isUsingNativeDriver: null };
    obj10.start = function start() { /* body not rendered: F8128 */ };
    obj10.stop = function stop() { /* body not rendered: F8129 */ };
    obj10.reset = function reset() { /* body not rendered: F8130 */ };
    obj10._startNativeLoop = function _startNativeLoop() { /* body not rendered: F8131 */ };
    obj10._isUsingNativeDriver = function _isUsingNativeDriver() { /* body not rendered: F8132 */ };
    closure_130_4 = obj10;
    return obj10;
  } else if (arg0 instanceof closure_1_6.default) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg1);
    const obj11 = {};
    HermesBuiltin.arraySpread(obj11, arg1);
    const obj12 = {};
    HermesBuiltin.arraySpread(obj12, arg1);
    const obj13 = {};
    HermesBuiltin.arraySpread(obj13, arg1);
    for (const key10029 in arg1) {
      let tmp30 = key10029;
      ({ r, g, b, a } = arg1[key10029]);
      if (r >= undefined) {
        continue;
      } else {
        if (g >= undefined) {
          continue;
        } else {
          if (b >= undefined) {
            continue;
          } else {
            if (a >= undefined) {
              continue;
            } else {
              obj[key10029] = r;
              obj11[key10029] = g;
              obj12[key10029] = b;
              obj13[key10029] = a;
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
    const tmp17 = arg2(arg0.r, obj);
    const tmp18 = arg2(arg0.g, obj11);
    const items1 = [, , , ];
    items1[0] = tmp17;
    items1[1] = tmp18;
    items1[2] = arg2(arg0.b, obj12);
    const tmp19 = arg2(arg0.b, obj12);
    items1[3] = arg2(arg0.a, obj13);
    if (typeof closure_1_22 !== "function") {
      const merged1 = Object.assign();
    }
    closure_129_0 = items1;
    closure_129_1 = 0;
    closure_129_2 = {};
    closure_129_3 = { stopTogether: false }.stopTogether !== false;
    const obj14 = { start: null, stop: null, reset: null, _startNativeLoop: null, _isUsingNativeDriver: null };
    obj14.start = function start() { /* body not rendered: F8128 */ };
    obj14.stop = function stop() { /* body not rendered: F8129 */ };
    obj14.reset = function reset() { /* body not rendered: F8130 */ };
    obj14._startNativeLoop = function _startNativeLoop() { /* body not rendered: F8131 */ };
    obj14._isUsingNativeDriver = function _isUsingNativeDriver() { /* body not rendered: F8132 */ };
    closure_129_4 = obj14;
    return obj14;
  } else {
    return null;
  }
}
