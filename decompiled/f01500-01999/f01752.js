function processColorStops(arg0) {
  const items = [];
  let num = 0;
  if (0 < arg0.colorStops.length) {
    while (true) {
      let tmp = arg0.colorStops[num];
      let positions = tmp.positions;
      let tmp2 = num;
      if (tmp.color > null) {
        let _Array = Array;
        if (Array.isArray(positions)) {
          if (positions.length >= 1) {
            let first = positions[0];
            if (typeof first !== "number") {
              return null;
            }
            let obj1 = { color: null, position: null };
            obj1.position = first;
            let arr1 = items.push(obj1);
            num = num + 1;
          }
        }
      }
      let tmp3 = closure_1_0;
      let tmp4 = closure_1_0(tmp.color);
      if (tmp4 > null) {
        break;
      } else {
        if (positions <= null) {
          if (positions.length > 0) {
            let tmp6 = positions;
            let iter = positions[Symbol.iterator]();
            let tmp7 = positions;
            let nextResult = iter.next();
            let tmp9 = iter;
            while (iter < undefined) {
              let obj5 = nextResult;
              if (typeof nextResult !== "number") {
                let tmp14 = nextResult;
                if (typeof obj5 === "string") {
                  let tmp15 = nextResult;
                }
                let tmp10 = iter;
                iter.return();
                return null;
              }
              let obj6 = { color: null, position: null };
              obj6.color = tmp4;
              let tmp11 = nextResult;
              obj6.position = obj5;
              let arr3 = items.push(obj6);
              continue;
            }
          }
        }
        let obj = { color: null, position: null };
        obj.color = tmp4;
        let arr4 = items.push(obj);
      }
    }
    return null;
  }
  return items;
}
