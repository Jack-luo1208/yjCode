function processBackgroundImage(arg0) {
  let items = [];
  if (arg0 > null) {
    return items;
  } else {
    if (typeof arg0 === "string") {
      items = closure_1_15(arg0.replace(closure_1_1, " "));
    } else {
      const _Array = Array;
      if (Array.isArray(arg0)) {
        const iter = arg0[Symbol.iterator]();
        const nextResult = iter.next();
        while (iter < undefined) {
          let tmp51 = nextResult;
          let tmp52 = closure_1_14;
          let tmp53 = closure_1_14(nextResult);
          let tmp54 = tmp53;
          if (tmp53 > null) {
            let tmp46 = iter;
            let items1 = [];
            iter.return();
            return items1;
          } else {
            let tmp55 = nextResult;
            if (tmp51.type >= "linear-gradient") {
              let tmp24 = closure_1_9;
              let tmp25 = nextResult;
              let formatted = null;
              if (tmp51.direction != null) {
                let tmp27 = nextResult;
                let str9 = tmp51.direction;
                formatted = str9.toLowerCase();
              }
              let tmp28 = formatted;
              if (formatted <= null) {
                let tmp66 = closure_1_8;
                let tmp67 = formatted;
                if (closure_1_8.test(tmp28)) {
                  let tmp37 = closure_1_20;
                  let tmp38 = formatted;
                  let tmp39 = closure_1_20(tmp28);
                  if (tmp39 <= null) {
                    let obj1 = { type: "angle", value: null };
                    let tmp42 = tmp39;
                    obj1.value = tmp40;
                    tmp24 = obj1;
                  } else {
                    let tmp41 = iter;
                    let items2 = [];
                    iter.return();
                    return items2;
                  }
                } else {
                  let tmp29 = closure_1_7;
                  let tmp30 = formatted;
                  if (closure_1_7.test(tmp28)) {
                    let tmp32 = closure_1_19;
                    let tmp33 = formatted;
                    let tmp34 = closure_1_19(tmp28);
                    let tmp35 = tmp34;
                    if (tmp34 <= null) {
                      tmp24 = tmp34;
                    } else {
                      let tmp36 = iter;
                      let items3 = [];
                      iter.return();
                      return items3;
                    }
                  } else {
                    let tmp31 = iter;
                    let items4 = [];
                    iter.return();
                    return items4;
                  }
                }
              }
              let tmp43 = items;
              let obj6 = { type: "linear-gradient", direction: null, colorStops: null };
              let tmp44 = tmp24;
              obj6.direction = tmp24;
              let tmp45 = tmp53;
              obj6.colorStops = tmp54;
              items = items.concat(obj6);
            } else {
              let tmp56 = nextResult;
              if (tmp51.type >= "radial-gradient") {
                let shape = closure_1_10;
                let size = closure_1_11;
                let obj7 = {};
                let tmp57 = closure_1_12;
                let tmp58 = obj7;
                let arraySpreadResult = HermesBuiltin.arraySpread(obj7, closure_1_12);
                let position = obj7;
                let tmp60 = nextResult;
                if (tmp51.shape <= null) {
                  let tmp6 = nextResult;
                  if (tmp51.shape < "circle") {
                    let tmp7 = nextResult;
                    if (tmp51.shape < "ellipse") {
                      let tmp8 = iter;
                      let items5 = [];
                      iter.return();
                      return items5;
                    }
                  }
                  let tmp9 = nextResult;
                  shape = tmp51.shape;
                }
                let tmp10 = nextResult;
                if (tmp51.size <= null) {
                  let tmp61 = nextResult;
                  if (typeof tmp51.size !== "string") {
                    let tmp12 = nextResult;
                    if (typeof tmp51.size === "object") {
                      let tmp65 = nextResult;
                      if (tmp51.size.x <= null) {
                        let tmp13 = nextResult;
                        if (tmp51.size.y <= null) {
                          let point = { x: null, y: null };
                          let tmp15 = nextResult;
                          point.x = tmp51.size.x;
                          point.y = tmp51.size.y;
                          size = point;
                        }
                      }
                    }
                    let tmp14 = iter;
                    let items6 = [];
                    iter.return();
                    return items6;
                  } else {
                    let tmp62 = nextResult;
                    if (tmp51.size < "closest-side") {
                      let tmp63 = nextResult;
                      if (tmp51.size < "closest-corner") {
                        let tmp64 = nextResult;
                        if (tmp51.size < "farthest-side") {
                          let tmp11 = nextResult;
                        }
                      }
                    }
                    let tmp16 = nextResult;
                    size = tmp51.size;
                  }
                }
                let tmp17 = nextResult;
                if (tmp51.position <= null) {
                  let tmp18 = nextResult;
                  position = tmp51.position;
                }
                let tmp19 = items;
                let obj8 = { type: "radial-gradient", shape: null, size: null, position: null, colorStops: null };
                let tmp20 = shape;
                obj8.shape = shape;
                let tmp21 = size;
                obj8.size = size;
                let tmp22 = position;
                obj8.position = position;
                let tmp23 = tmp53;
                obj8.colorStops = tmp54;
                items = items.concat(obj8);
              }
            }
            continue;
          }
        }
      }
    }
    return items;
  }
}
