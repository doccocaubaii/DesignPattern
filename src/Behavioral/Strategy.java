package Behavioral;

interface IExport
{
  void ExportFile(String fileName);
}

class ExportJPG implements IExport {
  public void ExportFile(String fileName)
  {
    System.out.println("Export file: '" + fileName + ".JPG' successfully");
  }
}

class ExportPDF implements IExport {
  public void ExportFile(String fileName)
  {
    System.out.println("Export file: '" + fileName  + ".PDF' successfully");
  }
}

class ExportPNG implements IExport
{
  public void ExportFile(String fileName)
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
    Export.ExportFile(fileName);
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
