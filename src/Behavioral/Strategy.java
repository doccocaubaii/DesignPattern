package Behavioral;

interface IExport
{
  void exportFile(String fileName);
}

class ExportJPG implements IExport {
  public void exportFile(String fileName)
  {
    System.out.println("Export file: '" + fileName + ".JPG' successfully");
  }
}

class ExportPDF implements IExport {
  public void exportFile(String fileName)
  {
    System.out.println("Export file: '" + fileName  + ".PDF' successfully");
  }
}

class ExportPNG implements IExport
{
  public void exportFile(String fileName)
  {
    System.out.println("Export file: '" + fileName + ".PNG' successfully");
  }
}


class ExportContext
{
  private IExport Export;

  public ExportContext(IExport Export)
  {
    this.Export = Export;
  }
  public void SetStrategy(IExport Export)
  {
    this.Export = Export;
  }
  public void CreateArchive(String fileName)
  {
    Export.exportFile(fileName);
  }
}


public class Strategy {
  public static void main(String[] args)
  {
    ExportContext ctx = new ExportContext(new ExportPNG());
    ctx.CreateArchive("Mushroom");
    ctx.SetStrategy(new ExportJPG());
    ctx.CreateArchive("Mushroom");
    ctx.SetStrategy(new ExportPDF());
    ctx.CreateArchive("Mushroom");
  }
}
