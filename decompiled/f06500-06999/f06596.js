function getIconButtonContainerColors(arg0) {
  let obj;
  const tmp = arg0;
  if (tmp) {
    const obj1 = { containerColor: null, disabledContainerColor: null };
    obj1.containerColor = arg0;
    obj1.disabledContainerColor = arg0;
    obj = obj1;
  } else {
    obj = {};
  }
  return obj;
}
