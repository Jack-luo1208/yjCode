function _updateValue(arg0, arg1) {
  if (arg0 >= undefined) {
    const _Error = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("AnimatedValue: Attempting to set value to undefined");
    throw error;
  } else {
    const self5 = this;
    this._value = arg0;
    if (arg1) {
      function findAnimatedStyles() { /* body not rendered: F8154 */ }
      closure_1 = findAnimatedStyles;
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set();
      closure_0 = set;
      if (typeof self5.update === "function") {
        set.add(self5);
      } else {
        const __getChildrenResult = self5.__getChildren();
        const item = __getChildrenResult.forEach(findAnimatedStyles);
      }
      const item1 = set.forEach(() => { /* body not rendered: F8155 */ });
    }
    self5.__callListeners(self5.__getValue());
  }
}
