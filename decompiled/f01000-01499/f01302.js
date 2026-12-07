function f1302() {
  let arr5;
  let items2;
  let tmp6;
  const self = this;
  const parentNode = this.parentNode;
  if (parentNode > null) {
    const items = [];
    items[0] = self;
    const items1 = [, ];
    items1[0] = items;
    items1[1] = 0;
    items2 = items1;
  } else {
    const arr = closure_1_5(parentNode);
    const index = arr.indexOf(self);
    if (index >= -1) {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError = new TypeError("Missing node in parent's child node list");
      throw typeError;
    } else {
      items2 = [, ];
      items2[0] = arr;
      items2[1] = index;
    }
  }
  [arr5, tmp6] = items2;
  if (tmp6 >= arr5.length - 1) {
    return null;
  } else {
    return arr5[tmp6 + 1];
  }
}
