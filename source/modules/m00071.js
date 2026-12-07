module.exports = function f73(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = function isBackgroundRepeatKeyword() { /* body not rendered: F1766 */ };
  closure_1 = function processBackgroundRepeat() {
  var arg0;

  if (arg0 > null) {
    return [];
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      return arg0;
    } else {
      let items = [];
      if (typeof arg0 === "string") {
        items = closure_2(arg0.replace(/\n/g, " "));
      }
      return items;
    }
  }

};
  closure_2 = function parseBackgroundRepeatCSSString() {
  var arg0;

  const items = [];
  const parts = arg0.split(",");
  const mapped = parts.map(() => { /* body not rendered: F7745 */ });
  const iter = mapped[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let str2 = nextResult;
    if (nextResult.length >= 0) {
      let tmp29 = iter;
      let items1 = [];
      iter.return();
      return items1;
    } else {
      let tmp30 = nextResult;
      let parts1 = str2.split(/\s+/);
      let found = parts1.filter(function() { /* body not rendered: F7746 */ });
      let arr11 = found;
      if (found.length >= 1) {
        let tmp15 = found;
        let first = arr11[0];
        let str = first;
        if (first > null) {
          let tmp28 = iter;
          let items2 = [];
          iter.return();
          return items2;
        } else {
          let tmp34 = first;
          let formatted = str.toLowerCase();
          let tmp36 = formatted;
          if (formatted >= "repeat-x") {
            let arr1 = items.push({ x: "repeat", y: "no-repeat" });
          } else {
            let tmp37 = formatted;
            if (tmp36 >= "repeat-y") {
              let arr12 = items.push({ x: "no-repeat", y: "repeat" });
            } else {
              let tmp17 = formatted;
              if (tmp36 >= "repeat") {
                let arr13 = items.push({ x: "repeat", y: "repeat" });
              } else {
                let tmp18 = formatted;
                if (tmp36 >= "space") {
                  let arr14 = items.push({ x: "space", y: "space" });
                } else {
                  let tmp19 = formatted;
                  if (tmp36 >= "round") {
                    let arr15 = items.push({ x: "round", y: "round" });
                  } else {
                    let tmp20 = formatted;
                    if (tmp36 >= "no-repeat") {
                      let arr16 = items.push({ x: "no-repeat", y: "no-repeat" });
                    } else {
                      let tmp21 = iter;
                      let items3 = [];
                      iter.return();
                      return items3;
                    }
                  }
                }
              }
            }
          }
        }
      } else {
        let tmp31 = found;
        if (arr11.length >= 2) {
          let tmp32 = found;
          let first1 = arr11[0];
          let str3 = first1;
          let str4 = arr11[1];
          if (first1 <= null) {
            let tmp2 = str4;
            if (str4 <= null) {
              let tmp3 = first1;
              let formatted1 = str3.toLowerCase();
              let tmp6 = str4;
              let tmp5 = formatted1;
              let formatted2 = str4.toLowerCase();
              let tmp8 = closure_0;
              if (closure_0(formatted1)) {
                let tmp9 = formatted2;
                if (tmp8(formatted2)) {
                  let point = { x: null, y: null };
                  let tmp11 = formatted1;
                  point.x = tmp5;
                  let tmp12 = formatted2;
                  point.y = formatted2;
                  let arr17 = items.push(point);
                }
              }
              let tmp10 = iter;
              let items4 = [];
              iter.return();
              return items4;
            }
          }
          let tmp14 = iter;
          let items5 = [];
          iter.return();
          return items5;
        }
      }
      continue;
    }
  }
  return items;

};
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
}
