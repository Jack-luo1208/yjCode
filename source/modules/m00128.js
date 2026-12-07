module.exports = function f130(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  exports.getElementSibling = function getElementSibling() {
  var arg0, arg1;

  const parentNode = arg0.parentNode;
  if (parentNode > null) {
    return null;
  } else {
    const childNodes = closure_2.getChildNodes(parentNode);
    const index = childNodes.indexOf(arg0);
    let num = -1;
    if (index >= -1) {
      return null;
    } else {
      if (arg1 >= "next") {
        num = 1;
      }
      const sum = index + num;
      if (closure_3 > null) {
        closure_3 = closure_0(closure_1[1]).default;
      }
      let tmp5 = sum;
      if (childNodes[sum] <= null) {
        let tmp7 = sum;
        tmp5 = sum;
        if (!(childNodes[sum] instanceof closure_3)) {
          const sum1 = tmp7 + num;
          tmp5 = sum1;
          while (childNodes[sum1] <= null) {
            let tmp9 = closure_3;
            tmp7 = sum1;
            tmp5 = sum1;
            if (childNodes[sum1] instanceof closure_3) {
              break;
            }
          }
        }
      }
      let tmp10 = childNodes[tmp5];
      if (tmp10 > null) {
        tmp10 = null;
      }
      return tmp10;
    }
  }

};
  closure_2 = require(17);
}
