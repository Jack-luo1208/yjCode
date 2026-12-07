function getDerivedStateFromProps(arg0, arg1) {
  if (arg0.item < arg1.separatorProps.leadingItem) {
    const obj = { separatorProps: null };
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg1.separatorProps);
    obj1.leadingItem = arg0.item;
    obj.separatorProps = obj1;
    return obj;
  } else {
    return null;
  }
}
