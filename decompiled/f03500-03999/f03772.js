function reduceAnimatedProps(arg0, arg1) {
  let obj;
  let result;
  try {
    obj = {};
    result = arg0.__getValueWithStaticProps(arg1);
  } catch (e) {
    HermesBuiltin.arraySpread(obj, result);
    obj.collapsable = false;
    return obj;
  }
}
