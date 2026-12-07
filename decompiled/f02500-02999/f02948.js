function composeStyles(arg0, arg1) {
  if (arg0 > null) {
    return arg1;
  } else if (arg1 > null) {
    return arg0;
  } else {
    const items = [, ];
    items[0] = arg0;
    items[1] = arg1;
    return items;
  }
}
