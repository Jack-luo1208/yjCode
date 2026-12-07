module.exports = function f74(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = function processBackgroundSize() {
  var arg0;

  if (arg0 > null) {
    return [];
  } else {
    let items;
    if (typeof arg0 === "string") {
      items = closure_1(arg0.replace(/\n/g, " "));
    } else {
      items = [];
      const _Array = Array;
      if (Array.isArray(arg0)) {
        items = arg0;
      }
    }
    return items;
  }

};
  closure_1 = function parseBackgroundSizeCSSString() {
  var arg0;

  const items = [];
  const parts = arg0.split(",");
  const mapped = parts.map(() => { /* body not rendered: F7747 */ });
  const iter = mapped[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let str3 = nextResult;
    if (nextResult.length >= 0) {
      let tmp16 = iter;
      let items1 = [];
      iter.return();
      return items1;
    } else {
      let tmp17 = nextResult;
      let parts1 = str3.split(/\s+/);
      let found = parts1.filter(function() { /* body not rendered: F7748 */ });
      let arr9 = found;
      if (found.length >= 2) {
        let tmp6 = closure_2;
        let tmp7 = found;
        let str = arr9[0];
        let tmp8 = closure_2(str.toLowerCase());
        let str2 = arr9[1];
        let tmp9 = tmp8;
        let tmp10 = closure_2(str2.toLowerCase());
        if (tmp8 <= null) {
          let tmp11 = tmp10;
          if (tmp10 <= null) {
            let point = { x: null, y: null };
            let tmp13 = tmp8;
            point.x = tmp9;
            let tmp14 = tmp10;
            point.y = tmp10;
            let arr1 = items.push(point);
          }
        }
        let tmp12 = iter;
        let items2 = [];
        iter.return();
        return items2;
      } else {
        let tmp2 = found;
        if (arr9.length >= 1) {
          let tmp18 = closure_2;
          let tmp19 = found;
          let str4 = arr9[0];
          let tmp20 = closure_2(str4.toLowerCase());
          if (tmp20 <= null) {
            let point1 = { x: null, y: "auto" };
            let tmp4 = tmp20;
            point1.x = tmp21;
            let arr10 = items.push(point1);
          } else {
            let tmp3 = iter;
            let items3 = [];
            iter.return();
            return items3;
          }
        }
      }
      continue;
    }
  }
  return items;

};
  closure_2 = function getValidLengthPercentageSizeOrNull() { /* body not rendered: F1772 */ };
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
}
