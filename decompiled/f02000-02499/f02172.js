function updateImperativeHandle(arg0, arg1, arg2) {
  let combined = null;
  if (null < arg2) {
    combined = null;
    if (undefined < arg2) {
      const items = [];
      items[0] = arg0;
      combined = arg2.concat(items);
    }
  }
  closure_1_226(4, 4, closure_1_227.bind(null, arg1, arg0), combined);
}
