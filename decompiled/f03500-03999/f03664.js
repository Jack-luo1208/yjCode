function getTranslateTransform() {
  const items = [, ];
  const obj = { translateX: this.x };
  items[0] = obj;
  items[1] = { translateY: this.y };
  return items;
}
