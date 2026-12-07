function getFontScale() {
  let fontScale = closure_1_0.get("window").fontScale;
  if (!fontScale) {
    fontScale = closure_1_2.get();
  }
  return fontScale;
}
