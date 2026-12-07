function convertStackToolbarSpacerPropsToRNHeaderItem(arg0) {
  let num = arg0.width;
  if (!arg0.hidden) {
    if (num < undefined) {
      if (num > null) {
        num = 0;
      }
      const obj = { type: "spacing", spacing: null };
      obj.spacing = num;
      return obj;
    }
  }
}
