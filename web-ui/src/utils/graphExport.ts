/**
 * Utilities for exporting graphs to PNG and SVG formats.
 */
import html2canvas from 'html2canvas';
import { saveAs } from 'file-saver';
import { toSvg } from 'html-to-image';

/**
 * Exports the React Flow graph to PNG format.
 *
 * @param reactFlowInstance React Flow instance
 * @param filename output filename (without extension)
 */
export async function exportGraphToPNG(
  reactFlowInstance: any,
  filename: string = 'dependency-graph'
): Promise<void> {
  if (!reactFlowInstance) {
    throw new Error('React Flow instance not available');
  }

  try {
    // Get the React Flow viewport element
    const viewport = document.querySelector('.react-flow__viewport') as HTMLElement;
    if (!viewport) {
      throw new Error('React Flow viewport not found');
    }

    // Use html2canvas to capture the viewport
    const canvas = await html2canvas(viewport, {
      backgroundColor: '#ffffff',
      scale: 2, // Higher quality
      useCORS: true,
      logging: false,
    });

    // Convert canvas to blob and download
    canvas.toBlob((blob) => {
      if (blob) {
        saveAs(blob, `${filename}.png`);
      }
    });
  } catch (error) {
    console.error('Error exporting to PNG:', error);
    throw error;
  }
}

/**
 * Exports the React Flow graph to SVG format.
 *
 * @param reactFlowInstance React Flow instance
 * @param filename output filename (without extension)
 */
export async function exportGraphToSVG(
  reactFlowInstance: any,
  filename: string = 'dependency-graph'
): Promise<void> {
  if (!reactFlowInstance) {
    throw new Error('React Flow instance not available');
  }

  try {
    // Get the React Flow viewport element
    const viewport = document.querySelector('.react-flow__viewport') as HTMLElement;
    if (!viewport) {
      throw new Error('React Flow viewport not found');
    }

    // Use html-to-image to convert to SVG
    const svgDataUrl = await toSvg(viewport, {
      backgroundColor: '#ffffff',
      quality: 1.0,
    });

    // Convert data URL to blob and download
    const response = await fetch(svgDataUrl);
    const blob = await response.blob();
    saveAs(blob, `${filename}.svg`);
  } catch (error) {
    console.error('Error exporting to SVG:', error);
    throw error;
  }
}
