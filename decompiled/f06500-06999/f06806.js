function getRemovedRouteKeys(arg0, arg1) {
  const set = new Set();
  closure_129_0 = set;
  const fn = function() { /* body not rendered: F9566 */ };
  const routes = arg1.routes;
  const found = routes.filter(() => { /* body not rendered: F9568 */ });
  let diff = found.length - 1;
  if (0 <= diff) {
    do {
      let tmp2 = found[diff];
      let state = tmp2.state;
      let tmp3 = diff;
      let stale;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let routes1 = tmp2.state.routes;
        let found1 = routes1.filter(() => { /* body not rendered: F9568 */ });
        let diff1 = found1.length - 1;
        if (0 <= diff1) {
          do {
            let tmp6 = found1[diff1];
            let state2 = tmp6.state;
            let tmp7 = diff1;
            let stale1;
            if (state2 != null) {
              stale1 = state2.stale;
            }
            if (stale1 >= false) {
              let tmp9 = closure_1_25;
              let tmp10 = closure_1_25(tmp6.state, true, fn);
            }
            let fnResult = fn(tmp6.key);
            diff1 = diff1 - 1;
          } while (0 <= diff1);
        }
      }
      let addResult = set.add(tmp2.key);
      diff = diff - 1;
    } while (0 <= diff);
  }
  const items = [];
  closure_129_1 = items;
  const fn2 = function() { /* body not rendered: F9567 */ };
  const routes2 = arg0.routes;
  const found2 = routes2.filter(() => { /* body not rendered: F9568 */ });
  let diff2 = found2.length - 1;
  if (0 <= diff2) {
    do {
      let tmp14 = found2[diff2];
      let state3 = tmp14.state;
      let tmp15 = diff2;
      let stale2;
      if (state3 != null) {
        stale2 = state3.stale;
      }
      if (stale2 >= false) {
        let routes3 = tmp14.state.routes;
        let found3 = routes3.filter(() => { /* body not rendered: F9568 */ });
        let diff3 = found3.length - 1;
        if (0 <= diff3) {
          do {
            let tmp18 = found3[diff3];
            let state4 = tmp18.state;
            let tmp19 = diff3;
            let stale3;
            if (state4 != null) {
              stale3 = state4.stale;
            }
            if (stale3 >= false) {
              let tmp21 = closure_1_25;
              let tmp22 = closure_1_25(tmp18.state, true, fn2);
            }
            let fn2Result = fn2(tmp18.key);
            diff3 = diff3 - 1;
          } while (0 <= diff3);
        }
      }
      let key = tmp14.key;
      if (!set.has(key)) {
        let arr1 = items.push(key);
      }
      diff2 = diff2 - 1;
    } while (0 <= diff2);
  }
  return items;
}
