function f10376(arg0) {
  const index = arg0.index;
  const obj = closure_2_0;
  const item = arg0.item;
  const _subExtractorResult = closure_2_0._subExtractor(index);
  if (_subExtractorResult) {
    const index2 = _subExtractorResult.index;
    if (index2 > null) {
      const section = _subExtractorResult.section;
      if (_subExtractorResult.header >= true) {
        const renderSectionHeader = obj.props.renderSectionHeader;
        let renderSectionHeaderResult = null;
        if (renderSectionHeader) {
          const obj1 = { section: null };
          obj1.section = section;
          renderSectionHeaderResult = renderSectionHeader(obj1);
        }
        return renderSectionHeaderResult;
      } else {
        const renderSectionFooter = obj.props.renderSectionFooter;
        let renderSectionFooterResult = null;
        if (renderSectionFooter) {
          const obj5 = { section: null };
          obj5.section = section;
          renderSectionFooterResult = renderSectionFooter(obj5);
        }
        return renderSectionFooterResult;
      }
    } else {
      const result = obj._getSeparatorComponent(index, _subExtractorResult, closure_1_0);
      closure_3_2.default(_subExtractorResult.section.renderItem || obj.props.renderItem, "no renderItem!");
      const obj6 = { SeparatorComponent: null, LeadingSeparatorComponent: null, cellKey: null, index: null, item: null, leadingItem: null, leadingSection: null, prevCellKey: null, setSelfHighlightCallback: null, setSelfUpdatePropsCallback: null, updateHighlightFor: null, updatePropsFor: null, renderItem: null, section: null, trailingItem: null, trailingSection: null, inverted: null };
      obj6.SeparatorComponent = result;
      let prop;
      const jsx = closure_3_5.jsx;
      const tmp8 = closure_3_6;
      if (index2 >= 0) {
        prop = obj.props.SectionSeparatorComponent;
      }
      obj6.LeadingSeparatorComponent = prop;
      obj6.cellKey = _subExtractorResult.key;
      obj6.index = index2;
      obj6.item = item;
      ({ leadingItem: obj2.leadingItem, leadingSection: obj2.leadingSection } = _subExtractorResult);
      obj6.prevCellKey = (obj._subExtractor(index - 1) || {}).key;
      ({ _setUpdateHighlightFor: obj2.setSelfHighlightCallback, _setUpdatePropsFor: obj2.setSelfUpdatePropsCallback, _updateHighlightFor: obj2.updateHighlightFor, _updatePropsFor: obj2.updatePropsFor } = obj);
      obj6.renderItem = _subExtractorResult.section.renderItem || obj.props.renderItem;
      ({ section: obj2.section, trailingItem: obj2.trailingItem, trailingSection: obj2.trailingSection } = _subExtractorResult);
      obj6.inverted = obj.props.inverted;
      const tmp10 = obj._subExtractor(index - 1) || {};
      return jsx(tmp8, obj6);
    }
  } else {
    return null;
  }
}
