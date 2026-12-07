function f10324(arg0, arg1) {
  const point = closure_1_0[arg1];
  if (arg0 instanceof closure_2_2.default) {
    if (typeof point === "number") {
      arg0.setValue(point);
    }
  } else if (arg0 instanceof closure_2_3.default) {
    if (typeof point === "object") {
      const x = arg0.x;
      const x2 = point.x;
      if (x instanceof tmp2.default) {
        if (typeof x2 === "number") {
          x.setValue(x2);
        }
      } else if (x instanceof tmp3.default) {
        if (typeof x2 === "object") {
          closure_1_1(x.x, x2.x);
          closure_1_1(x.y, x2.y);
        }
      } else if (typeof x === "object") {
        for (const key10017 in x) {
          let tmp21 = key10017;
          let tmp22 = closure_1_1;
          let tmp23 = closure_1_1(x[key10017], x2[key10017]);
          continue;
        }
      }
      const y = arg0.y;
      const y2 = point.y;
      if (y instanceof closure_2_2.default) {
        if (typeof y2 === "number") {
          y.setValue(y2);
        }
      } else if (y instanceof closure_2_3.default) {
        if (typeof y2 === "object") {
          closure_1_1(y.x, y2.x);
          closure_1_1(y.y, y2.y);
        }
      } else if (typeof y === "object") {
        for (const key10026 in y) {
          let tmp29 = key10026;
          let tmp30 = closure_1_1;
          let tmp31 = closure_1_1(y[key10026], y2[key10026]);
          continue;
        }
      }
    }
  } else if (typeof arg0 === "object") {
    for (const key10010 in arg0) {
      let tmp9 = key10010;
      let point2 = arg0[key10010];
      let point3 = point[key10010];
      let tmp10 = closure_2_2;
      if (point2 instanceof closure_2_2.default) {
        if (typeof point3 !== "number") {
          continue;
        } else {
          let setValueResult3 = point2.setValue(point3);
          continue;
        }
        continue;
      } else {
        let tmp4 = closure_2_3;
        if (point2 instanceof closure_2_3.default) {
          if (typeof point3 !== "object") {
            continue;
          } else {
            let tmp16 = closure_1_1;
            let tmp17 = closure_1_1(point2.x, point3.x);
            let tmp18 = closure_1_1(point2.y, point3.y);
            continue;
          }
          continue;
        } else {
          if (typeof point2 !== "object") {
            continue;
          } else {
            let tmp11 = point2;
            let keys = Object.keys();
            if (keys === undefined) {
              continue;
            } else {
              let tmp5 = keys[tmp];
              while (tmp5 !== undefined) {
                let tmp13 = tmp5;
                let tmp14 = closure_1_1;
                let tmp15 = closure_1_1(point2[tmp5], point3[tmp5]);
                continue;
              }
            }
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
  }
}
